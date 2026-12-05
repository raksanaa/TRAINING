import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// A tenant is one company/customer using our SaaS application.
class Tenant {
    private final int tenantId;
    private final String companyName;

    Tenant(int tenantId, String companyName) {
        this.tenantId = tenantId;
        this.companyName = companyName;
    }

    int getTenantId() {
        return tenantId;
    }

    String getCompanyName() {
        return companyName;
    }
}

// Each user belongs to exactly one tenant in this simple example.
class AppUser {
    private final int userId;
    private final String name;
    private final String role;
    private final int tenantId;

    AppUser(int userId, String name, String role, int tenantId) {
        this.userId = userId;
        this.name = name;
        this.role = role;
        this.tenantId = tenantId;
    }

    int getUserId() {
        return userId;
    }

    String getName() {
        return name;
    }

    String getRole() {
        return role;
    }

    int getTenantId() {
        return tenantId;
    }
}

// A project is owned by a tenant. The tenantId is used for data isolation.
class Project {
    private final int projectId;
    private final String projectName;
    private final int tenantId;

    Project(int projectId, String projectName, int tenantId) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.tenantId = tenantId;
    }

    int getProjectId() {
        return projectId;
    }

    String getProjectName() {
        return projectName;
    }

    int getTenantId() {
        return tenantId;
    }

    void display() {
        System.out.println("Project ID   : " + projectId);
        System.out.println("Project Name : " + projectName);
    }
}

// Stores tenant, user and project data for this learning application.
class SaaSRepository {
    private final Map<Integer, Tenant> tenants = new HashMap<>();
    private final Map<Integer, AppUser> users = new HashMap<>();
    private final List<Project> projects = new ArrayList<>();

    void addTenant(Tenant tenant) {
        tenants.put(tenant.getTenantId(), tenant);
    }

    void addUser(AppUser user) {
        users.put(user.getUserId(), user);
    }

    void addProject(Project project) {
        projects.add(project);
    }

    Tenant findTenant(int tenantId) {
        return tenants.get(tenantId);
    }

    AppUser findUser(int userId) {
        return users.get(userId);
    }

    List<Project> findProjectsByTenant(int tenantId) {
        List<Project> result = new ArrayList<>();

        for (Project project : projects) {
            if (project.getTenantId() == tenantId) {
                result.add(project);
            }
        }

        return result;
    }
}

// Handles business operations and ensures tenant data is isolated.
class SaaSService {
    private final SaaSRepository repository;

    SaaSService(SaaSRepository repository) {
        this.repository = repository;
    }

    void createProject(int userId, int projectId, String projectName) {
        AppUser user = repository.findUser(userId);

        if (user == null) {
            System.out.println("User not found. Project cannot be created.");
            return;
        }

        if (!user.getRole().equalsIgnoreCase("ADMIN")) {
            System.out.println("Only an ADMIN can create projects.");
            return;
        }

        Project project = new Project(
                projectId,
                projectName,
                user.getTenantId()
        );

        repository.addProject(project);
        System.out.println("Project created for " + getTenantName(user.getTenantId()));
    }

    void viewProjects(int userId) {
        AppUser user = repository.findUser(userId);

        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        Tenant tenant = repository.findTenant(user.getTenantId());

        System.out.println("\nProjects visible to " + user.getName()
                + " (" + tenant.getCompanyName() + "):");

        List<Project> tenantProjects =
                repository.findProjectsByTenant(user.getTenantId());

        if (tenantProjects.isEmpty()) {
            System.out.println("No projects available.");
            return;
        }

        for (Project project : tenantProjects) {
            project.display();
            System.out.println("--------------------");
        }
    }

    void viewProject(int userId, int projectId) {
        AppUser user = repository.findUser(userId);

        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        // Search only inside the current user's tenant.
        for (Project project :
                repository.findProjectsByTenant(user.getTenantId())) {

            if (project.getProjectId() == projectId) {
                System.out.println("\nProject details:");
                project.display();
                return;
            }
        }

        // Do not reveal whether another tenant owns this project.
        System.out.println("Project not found in your organization.");
    }

    private String getTenantName(int tenantId) {
        Tenant tenant = repository.findTenant(tenantId);
        return tenant == null ? "Unknown tenant" : tenant.getCompanyName();
    }
}

public class Main {
    public static void main(String[] args) {
        SaaSRepository repository = new SaaSRepository();

        // Create two separate companies (tenants).
        Tenant tenantA = new Tenant(1, "ABC Technologies");
        Tenant tenantB = new Tenant(2, "XYZ Solutions");

        repository.addTenant(tenantA);
        repository.addTenant(tenantB);

        // Add users under different tenants.
        AppUser userA = new AppUser(101, "Arun", "ADMIN", 1);
        AppUser userB = new AppUser(102, "Priya", "USER", 1);
        AppUser userC = new AppUser(201, "Kavin", "ADMIN", 2);

        repository.addUser(userA);
        repository.addUser(userB);
        repository.addUser(userC);

        SaaSService service = new SaaSService(repository);

        // Each admin creates projects for their own organization.
        service.createProject(101, 1001, "Employee Management");
        service.createProject(201, 2001, "Inventory Management");

        // A normal user cannot create a project.
        System.out.println("\nTrying project creation with a normal user:");
        service.createProject(102, 1002, "Unauthorized Project");

        // Each user sees only projects belonging to their tenant.
        service.viewProjects(101);
        service.viewProjects(201);

        // Tenant A attempts to access Tenant B's project.
        System.out.println("\nTrying to access another tenant's project:");
        service.viewProject(101, 2001);

        // Tenant B accesses its own project.
        System.out.println("\nAccessing own tenant's project:");
        service.viewProject(201, 2001);
    }
}

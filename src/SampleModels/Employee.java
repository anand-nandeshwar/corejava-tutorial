package SampleModels;

public class Employee {
    private String name;
    private String deptName;
    private int employeeId;

    public Employee(String name, String deptName, int employeeId){
        this.name= name;
        this.deptName = deptName;
        this.employeeId = employeeId;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

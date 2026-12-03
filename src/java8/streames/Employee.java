package java8.streames;

public class Employee {

    public Employee(String empName, String deptName) {
        this.empName = empName;
        this.deptName = deptName;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    private String empName;

    private String deptName;

}

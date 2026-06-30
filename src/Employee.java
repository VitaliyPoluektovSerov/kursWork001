public class Employee {
    private String name; // ФИО
    private int department; //отдел
    private int salary; // ЗП
    private int id;

    private static int count = 0;//Добавьте статическую переменную-счетчик, которая будет отвечать за id

    public Employee(String name, int department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.id = count;
        count++;
    }

    public int getIdEmployee() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = Integer.valueOf(salary);
    }

    public String printShortInfo() {
        return name + " " + salary;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Employee employee = (Employee) o;
        return salary == ((Employee) o).salary;
    }

    public String toString() {
        return "Работник ФИО - " + name + " отдел - " + department + " зарплата - " + salary;
    }


}

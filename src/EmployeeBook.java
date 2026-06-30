public class EmployeeBook {
    Employee[] book = new Employee[10];

    // печатаем список всех сотрудников
    public void getAllEmployees() {
        for (Employee element : book) {
            if (element != null) {
                System.out.println(element);
            } else break;
        }
    }


    // проверяем на пустую ячейку в ЕБ и если пустая есть добавляет сотрудника
    public boolean addEmployee(Employee newEmployee) {
        if (newEmployee == null) return false;
        for (int i = 0; i < book.length; i++) {
            if (book[i] == null) {
                book[i] = newEmployee;
                return true;
            }
        }
        return false;
    }

    // средняя зарплата
    public void aveSalary() {
        int sum = 0;
        int count = 0;
        for (Employee element : book) {
            if (element != null) {
                sum += element.getSalary();
                count++;
            } else break;
        }
        System.out.println(sum / count);
    }

    // расчет налогов по двум схемам
    public void getTax(String type) {
        switch (type) {
            case "PROPORTIONAL":
                for (Employee element : book) {
                    if (element != null) {
                        System.out.println(element.getSalary() * 0.13);
                    } else break;
                }
                break;
            case "PROGRESSIVE":
                for (Employee element : book) {
                    if (element != null) {
                        if (element.getSalary() <= 150) {
                            System.out.println(element.getSalary() * 0.13);
                        } else if (element.getSalary() > 150 && element.getSalary() <= 350) {
                            System.out.println(element.getSalary() * 0.17);
                        } else if (element.getSalary() > 350) {
                            System.out.println(element.getSalary() * 0.21);
                        }
                    } else break;
                }

                break;
        }
    }

    // индексация зарплаты отдела на процент
    public void indexationSalaryByIndex(int department, int index) {
        for (Employee element : book) {
            if (element == null) break;
            if (element.getDepartment() != department) {
                continue;
            } else {
                element.setSalary(element.getSalary() * index / 100 + element.getSalary());
            }
        }
    }

    public void getMaxSalary(int departament, int salary) {
        for (int i = 0; i < book.length; i++) {
            if (book[i] != null) {
                if (book[i].getDepartment() == departament && book[i].getSalary() > salary) {
                    System.out.println(i + " " + book[i].printShortInfo());
                    break;
                }
            } else break;
        }

    }

    public void getMinSalary(int wage, int employeeNumber) {
        int i = 0;
        int count = 0;
        while (i < book.length && count < employeeNumber) {
            if (book[i] == null) {
                break;
            }
            if (book[i].getSalary() < wage) {
                System.out.println(book[i]);
                count++;
            }
            i++;
        }
    }

    public boolean findEmployee(Employee employee) {
        for (Employee element : book) {
            if (element == null) return false;
            if (element.equals(employee)) {
                return true;
            }
        }
        return false;
    }

    public Employee findEmployeeId(int id) {
        for (int i = 0; i < book.length; i++) {
            if (book[i] != null && book[i].getIdEmployee() == id) {
                return book[i];
            }
        }
        System.out.println("Сотрудника с этим ИД не существует");
        return null;
    }

}




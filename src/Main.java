//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee rab1 = new Employee("Иванов Иван Иванович", 1, 450);
        Employee rab2 = new Employee("Рогов Иван Сергеевич", 2, 300);
        Employee rab3 = new Employee("Постникова Ольга Владимировна", 3, 250);
        Employee rab4 = new Employee("Усцов Роман Леонидович", 4, 170);
        Employee rab5 = new Employee("Сидиров Василий Николаевич", 2, 370);
        Employee rab6 = new Employee("Полуэктов Виталий Николаевич", 1, 390);
        Employee rab7 = new Employee("Лобанов Артем Андреевич", 3, 260);
        Employee rab8 = new Employee("Гринько Алла Эдуардовна", 4, 460);
        Employee rab9 = new Employee("Сударев Павел Витальевич", 4, 300);
        Employee rab10 = new Employee("Баьин Алексей Артемович", 3, 90);
        Employee rab11 = new Employee("Патрушев Виктор Романович", 2, 150);

        EmployeeBook eb = new EmployeeBook();
        eb.addEmployee(rab1);
        eb.addEmployee(rab2);
        eb.addEmployee(rab3);
        eb.addEmployee(rab4);
        eb.addEmployee(rab5);
        eb.addEmployee(rab6);
        eb.addEmployee(rab7);
        eb.addEmployee(rab8);
        eb.addEmployee(rab9);
        eb.addEmployee(rab10);
        eb.addEmployee(rab11);
        System.out.println("Проверка метода получить список свех сотрудников");
        eb.getAllEmployees();
        System.out.println("Вычисляем среднюю зарплату");
        eb.aveSalary();
        System.out.println("налоги по схеме PROPORTIONAL");
        eb.getTax("PROPORTIONAL");
        System.out.println("налоги по схеме PROGRESSIVE");
        eb.getTax("PROGRESSIVE");
        System.out.println("проиндексируем зарплату отделу 2 на 17 процентов");
        eb.indexationSalaryByIndex(2, 17);
        eb.getAllEmployees();
        System.out.println("Выводим сотрудников отдела с 4 с зарплатой больше 200");
        eb.getMaxSalary(4, 200);
        System.out.println("Вывод первых 3 сотрудников с зарплатой меньше 300");
        eb.getMinSalary(300, 3);
        System.out.println("Проверка equals на сотрудника в массиве в точки зрения бухучета");
        System.out.println(eb.findEmployee(rab5));
        System.out.println("Проверка добавления в свободную ячейку");
        System.out.println(eb.addEmployee(rab9));
        System.out.println("Получение сотрудника по ID = 5");
        System.out.println(eb.findEmployeeId(5));
    }
}
public class conditional {
    public static void main(String[] args) {
        int salary = 25400;
        if (salary >10000){
            salary = salary +2000;
        }
        else{
            salary = salary +1000;
        }
        System.out.println(salary);
        // multiple if-else
            if (salary > 30000){
                salary = salary + 3000;
            }
            else if (salary > 20000){
                salary = salary + 2000;
            }
            else{
                salary = salary + 1000;
            }
        System.out.println(salary);
    }
}

package software.ulpgc.kata1;

import java.time.LocalDate;
import java.time.Month;

public class Main {
    public static  void main(String[] args){
        Person person = new Person("Carlos", LocalDate.of(2003, Month.APRIL,22));
        System.out.println(person);
    }
}

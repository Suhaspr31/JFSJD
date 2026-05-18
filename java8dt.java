import java.time.*;

public class java8dt {
    public static void main(String[] args) {
        LocalDate ob = LocalDate.now();
        System.out.println(ob);
        LocalDate ob1 = LocalDate.of(2001, Month.FEBRUARY,25);
        System.out.println(ob1);
        LocalTime ob2 = LocalTime.now();
        System.out.println(ob2);
        LocalTime ob22 = LocalTime.of(7,48);
        System.out.println(ob22);
        LocalDateTime ob3 = LocalDateTime.now();
        System.out.println(ob3);
        LocalDateTime ob33 = LocalDateTime.of(2000, Month.MARCH,16,4,45,34,3455677);
        System.out.println(ob33);
        for(String i: ZoneId.getAvailableZoneIds())
        {
            System.out.println(i);
        }
        LocalTime ob44 = LocalTime.now(ZoneId.of("Asia/Singapore"));;
        System.out.println(ob44);
    }
}










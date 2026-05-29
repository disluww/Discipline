
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;








public class I_stsarted_java {
  public static void main(String[] args) {
LocalDate DateIStartedProgramming = LocalDate.of(2026,04,01 );
LocalDate Now = LocalDate.now();
long proshlo = ChronoUnit.DAYS.between(DateIStartedProgramming, Now);
System.out.println("Hello world!");
System.out.println("Прошло " + proshlo + " дней с того момента, как я изучаю Java)");
System.out.println("То есть "+ (double)(proshlo) / 365 +" лет");
System.out.println("То есть "+ (double)(proshlo)/365*12 +" месяцев");
System.out.println("То есть "+ (double)(proshlo)  *24 + " часов");
System.out.println("То есть "+ (double)(proshlo) * 24 *60+" минут");
System.out.println("То есть "+ (double)(proshlo) * 24 *60 * 60+" секунд");


}
}

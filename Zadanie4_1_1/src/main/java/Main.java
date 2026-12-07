/*
Kod bazowy programu Commit4_0: 
• Program dodaje do prostej bazy danych (pliku db.txt) dane odnośnie Studentów.
• Studenci dodawani są w klasie Main.
• Wszyscy studenci są wypisywani na końcu klasy Main.
• Klasa Service obsługuje odczyt i zapis do pliku bazy danych.
• Klasa Student reprezentuje pojedynczego studenta (Imię, Wiek).
*/

/*
Commit4_1.1. Zmodyfikuj plik Main tak, aby można było z konsoli dodawać nowego studenta

Commit4_1.2. Zmodyfikuj plik Main tak, aby można było na żądanie wypisać wszystkich studentów z bazy

Commit4_1.3. Zmodyfikuj plik Main i Student tak, aby można było z konsoli dodawać nowego studenta z innymi danymi

javac -d . src/main/java/Main.java src/main/java/Service.java src/main/java/Student.java && java -cp . Main
*/
import java.io.IOException;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    var scanner = new Scanner(System.in);
    Service s = new Service();
    boolean running = true;
    while (running) {
      System.out.println("1 - Dodaj studenta");
      System.out.println("2 - Wyświetl studentów");
      System.out.println("3 - Znajdź studenta");
      System.out.println("0 - Zakończ");
      int choice = scanner.nextInt();
      scanner.nextLine();
      switch (choice) {
        case 1:
          System.out.println("Podaj imie");
          String name = scanner.nextLine();
          System.out.println("Podaj wiek");
          int age = scanner.nextInt();
          scanner.nextLine();
          System.out.println("Podaj date urodzenia");
          String dob = scanner.nextLine();
          try {

            s.addStudent(new Student(name, age, dob));
            scanner.nextLine();
          } catch (IOException e) {
          }
          break;
        case 2:
          try {
            var students = s.getStudents();
            for (Student current : students) {
              System.out.println(current.ToString());
            }
          } catch (IOException e) {
          }
          break;
        case 3:
          System.out.println("Podaj imie do wyszukania");
          String sname = scanner.nextLine();
          Student found = s.findStudentByName(sname);
          if(found != null){
            System.out.println("Znaleziono " + found.GetName() +" "+ found.GetAge()+" "+ found.GetDob());
          }
          else{
            System.out.println("Nie znaleziono takiej osoby");
          }
          break;
        case 0:
          running = false;
          break;

        default:
          System.out.println("Nieprawidłowa opcja");
      }// switch
    } // while
  }// void main
}// main
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package studentmanagement;
import java.util.Scanner;
class StudentManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Roll Number: ");
            int roll = sc.nextInt();

            System.out.print("Enter Mark: ");
            int mark = sc.nextInt();

            System.out.println("\n--- Student Details ---");
            System.out.println("Name: " + name);
            System.out.println("Roll Number: " + roll);
            System.out.println("Mark: " + mark);
        }
        catch (Exception e) {
            System.out.println("Invalid Input!");
        }
        finally {
            sc.close();
            System.out.println("Program Completed");
        }
    }
}

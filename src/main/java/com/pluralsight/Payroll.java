package com.pluralsight;

import java.io.*;
import java.util.*;
import java.util.regex.*;

public class Payroll
{
    static Scanner input = new Scanner(System.in);
    public static void main()
    {
        FileReader fileReader;
        BufferedReader bufferedReader = null;

        FileOutputStream fileOutputStream;
        PrintStream printer = null;

        try
        {
            System.out.println("What file would you like to read? \n");
            String fileNameInput = input.nextLine();

            fileReader = new FileReader(fileNameInput);
            bufferedReader = new BufferedReader(fileReader);

            System.out.println("What would you like the new file to be called? \n");
            String fileNewInput = input.nextLine();

            fileOutputStream = new FileOutputStream(fileNewInput);
            printer = new PrintStream(fileOutputStream);

            printer.println("id|name|gross-pay");

            String line = bufferedReader.readLine();

            line = bufferedReader.readLine();

            while (line != null)
            {
                String[] employeeFields = line.split(Pattern.quote("|"));

                int iD = Integer.parseInt(employeeFields[0]);
                String name = employeeFields[1];
                double hoursWorked = Double.parseDouble(employeeFields[2]);
                double payRate = Double.parseDouble(employeeFields[3]);

                Employee employee = new Employee(iD, name, hoursWorked, payRate);

                printer.printf("%d|%s|%.2f\n", employee.getID(),
                        employee.getName(), employee.getGrossPay());

                System.out.printf("%d|%s|%.2f\n", employee.getID(),
                        employee.getName(), employee.getGrossPay());

                line = bufferedReader.readLine();

            }
        }

        catch (Exception e)
        {
            System.out.println("Something went wrong.");
        }

        finally
        {
            try
            {
                if (bufferedReader != null) {bufferedReader.close();}
                if (printer != null) {printer.close();}
            }
            catch (IOException e)
            {
                System.out.println("Something else went wrong.");
            }
        }

    }
}
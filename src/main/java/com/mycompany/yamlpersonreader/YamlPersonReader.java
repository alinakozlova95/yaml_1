/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.yamlpersonreader;
import java.util.List;
import data.DataLoader;
import data.YamlDataLoader;
import model.Person;
/**
 *
 * @author alina
 */

public class YamlPersonReader {

    public static void main(String[] args) {
        String filePath = "src/main/java/testFile/people.yml";

        if (args.length > 0) {
            filePath = args[0];
        }

        DataLoader loader = new YamlDataLoader();

        try {
            List<Person> people = loader.loadPeople(filePath);

            System.out.println("Список людей и их стиль танца: \n");

            for (Person person : people) {
                System.out.println("ФИО: " + person.getFullName());
                System.out.println("Стиль танца: " + person.getDanceStyle());
                System.out.println("\n");
            }

            System.out.println("\nВсего людей: " + people.size());
            System.out.println("\n");

        } catch (Exception e) {
            System.err.println("Ошибка при чтении YAML файла.");
            System.err.println("Указанный путь: " + filePath);
            System.err.println("Сообщение ошибки: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
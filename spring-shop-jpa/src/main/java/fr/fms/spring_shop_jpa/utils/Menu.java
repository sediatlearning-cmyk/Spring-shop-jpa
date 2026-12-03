package fr.fms.spring_shop_jpa.utils;

import java.util.Scanner;

import org.springframework.stereotype.Component;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Data
@AllArgsConstructor
@Component
public class Menu {

    public int getMenu(Scanner scanner) {
        int choice = 0;
        String STARS = "*******************************************************";
        String HYPHEN = "-------------------------------------------------------";

        System.out.println("Welcome to our item management application! ");
        System.out.println("Really looking forward to the web layer, because...");
        System.out.println(HYPHEN);
        System.out.println("1.Display all articles without pagination");
        System.out.println("2.Display all articles with pagination");
        System.out.println(STARS);
        System.out.println("3.Create a new article");
        System.out.println("4.Display an article");
        System.out.println("5.Update an article");
        System.out.println("6.Delete an article");
        System.out.println(STARS);
        System.out.println("7.Create a new category");
        System.out.println("8.Display a category");
        System.out.println("9.Update a category");
        System.out.println("10.Delete a category");
        System.out.println("11.Display all articles of a category");
        System.out.println(STARS);
        System.out.println("12.Exit the application");
        System.out.println(STARS);

        do {
            log.info("Please enter your choice: ");
            choice = Integer.parseInt(scanner.nextLine());
        } while (choice < 1 || choice > 12);
        return choice;
    }
}
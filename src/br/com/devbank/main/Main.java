package br.com.devbank.main;

import br.com.devbank.service.CurrencyConverter;
import br.com.devbank.util.UserMenu;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        while (true) {
            UserMenu.displayOptions();
            int option = UserMenu.getUserOption();
            if (option == 7) {
                System.out.println("ENCERRANDO O PROGRAMA...");
                break;
            }
            double amount = UserMenu.getAmount();
            String baseCode = String.valueOf(UserMenu.filterOptions(option).getClass());
            String targetCode = String.valueOf(UserMenu.filterOptions(option).getClass());


            CurrencyConverter converter = new CurrencyConverter();

            System.out.println(converter.convert(baseCode, targetCode, amount));
        }
    }

}

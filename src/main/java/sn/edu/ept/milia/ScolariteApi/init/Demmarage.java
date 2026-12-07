package sn.edu.ept.milia.ScolariteApi.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(Integer.MIN_VALUE) // pour dire qui demmarer en premier
@Component
public class Demmarage implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Démmarage");
    }
}

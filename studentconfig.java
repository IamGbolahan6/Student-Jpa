package com.training.demo.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@Configuration
public class studentconfig {


    CommandLineRunner commandLineRunne
            (Studentrepository repository) {
        return args -> {
                    new student(
                            id:'1L',
                    name:'Mariam',
                    email:"mariam.jamal@gmail.com",
                    LocalDate.of(2000, Month.JANUARY,dayOfMonth:5 );
                    age:21
            );

               repository.saveAll(
                       List.of(mariam, alex)
               );
        }



    }


}

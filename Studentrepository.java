package com.training.demo.student;

import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.stereotype.Repository;


@Repository
public interface Studentrepository
        extends JpaRepositoriesAutoConfiguration<student,Long> {

}


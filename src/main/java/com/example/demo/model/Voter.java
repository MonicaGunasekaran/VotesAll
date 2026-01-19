package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "voters_data")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Voter {

    @Id
    @Column(name = "epic_number")
    private String epicNumber;

    @Column(name = "voter_name")
    private String voterName;

    private Integer age;

    @Column(name = "booth_number")
    private Integer boothNumber;
}

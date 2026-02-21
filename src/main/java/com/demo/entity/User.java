package com.demo.entity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {

    @Id
    @Column(name = "cust_id")
    private String custId;

    private String name;
    private String email;
    private String contact;
    
    @JsonCreator
    public User(
        @JsonProperty("name") String name,
        @JsonProperty("email") String email,
        @JsonProperty("contact") String contact
    ) {
        this.name = name;
        this.email = email;
        this.contact = contact;
    }
}

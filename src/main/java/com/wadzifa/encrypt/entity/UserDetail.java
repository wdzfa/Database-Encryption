package com.wadzifa.encrypt.entity;

import org.hibernate.annotations.ColumnTransformer;

import com.wadzifa.encrypt.converter.StringAttributeConverter;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "tbl_users")
@Data
public class UserDetail {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 200, nullable = false)
    private String name;

    // sql-based
    // @ColumnTransformer(
    //     read = "AES_DECRYPT(UNHEX(email), 'this-is-test-key')",
    //     write = "HEX(AES_ENCRYPT(?,'this-is-test-key'))"
    // )
    // postgreSQL based (execute: CREATE EXTENSION IF NOT EXISTS pgcrypto;)
    @ColumnTransformer(
        read = "pgp_sym_decrypt(email, 'this-is-test-key')",
        write = "pgp_sym_encrypt(?, 'this-is-test-key')"
    ) 
    @Column(columnDefinition = "bytea", length = 200, nullable = false, unique = true)
    private String email;

    @Convert(converter = StringAttributeConverter.class)
    @Column(length = 200, nullable = false, unique = true)
    private String cardNumber;

    @Column(length = 200, nullable = false)
    private String expiry;
}

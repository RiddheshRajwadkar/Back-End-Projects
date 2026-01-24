package com.client.Helper;

import com.client.dto.ClientDTO;

import java.util.ArrayList;
import java.util.List;


//import java.util.ArrayList;
//import java.util.List;

public class ClientHelper {

//==========================Manually checking if string matching or not=============================================================================
//    public static List<String>validate(ClientDTO dto){
//
//        List<String> errors = new ArrayList<>();
//
//        if(dto.getClientFirstName() == null || !dto.getClientFirstName().matches("^[A-Z][a-z]{1,16}$")){
//            errors.add("client first name must have atleast 2 characters");
//        }
//
//        if(dto.getClientLastName() == null || !dto.getClientLastName().matches("^[A-Z][a-z]{1,16}$")){
//            errors.add("client last name must have atleast 2 characters");
//        }
//
//        if(dto.getEmail() == null || !dto.getEmail().matches("^[a-zA-Z0-9._%+-]+@gmail\\.com$")){
//            errors.add("Please enter valid email");
//        }
//        if(dto.getPhone() == null || !dto.getPhone().matches("^[0-9]{10,12}+$")){
//            errors.add("Enter valid phone");
//        }
//    return errors;
//    }

//=======================================Helper Validation Single method===============================================\\

    private static final String CLIENT_FIRST_NAME_REGEX = "^[A-Z][a-z]{1,16}$";
    private static final String CLIENT_LAST_NAME_REGEX = "^[A-Z][a-z]{1,16}$";
    private static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+[^.]@gmail\\.com$";
    private static final String PHONE_REGEX = "^[0-9]{10,12}+$";


    public static List<String> validate(ClientDTO dto) {
       List<String> errors = new ArrayList<>();

        if (dto.getClientFirstName() != null) {
            if (dto.getClientFirstName() == null || !dto.getClientFirstName().matches(CLIENT_FIRST_NAME_REGEX)) {
                errors.add("Client first name must start with a capital letter and contain 2–17 alphabetic characters.");
            }
        }

        if (dto.getClientLastName() != null) {
            if (dto.getClientLastName() == null || !dto.getClientLastName().matches(CLIENT_LAST_NAME_REGEX)) {
                errors.add("\nClient last name must start with a capital letter and contain 2–17 alphabetic characters.");
            }
        }

        if (dto.getEmail() != null) {
            if (dto.getEmail() == null || !dto.getEmail().matches(EMAIL_REGEX)) {
                errors.add("\nInvalid email. Must be a valid mail address.");
            }
        }

        if (dto.getPhone() != null) {
            if (dto.getPhone() == null || !dto.getPhone().matches(PHONE_REGEX)) {
                errors.add("\nPhone number must contain 10 to 12 digits only.");
            }
        }

        return errors;
    }

//=============================================Helper Validation with multiple method==================================================\\

    public static void validateClientFirstName(ClientDTO dto){
        if ( dto.getClientFirstName() != null) {
            if (dto.getClientFirstName() == null || !dto.getClientFirstName().matches(CLIENT_FIRST_NAME_REGEX)) {
              throw new IllegalArgumentException("Client first name must start with a capital letter and contain 2–17 alphabetic characters.");
           }
        }
    }

    public static void validateClientLastName(ClientDTO dto){
        if (dto.getClientLastName() != null) {
            if (dto.getClientLastName() == null || !dto.getClientLastName().matches(CLIENT_LAST_NAME_REGEX)) {
                throw new IllegalArgumentException("\nClient last name must start with a capital letter and contain 2–17 alphabetic characters.");
            }
        }
    }

    public static void validateClientEmail(ClientDTO dto) {
        if (dto.getEmail() != null) {
            if (dto.getEmail() == null || !dto.getEmail().matches(EMAIL_REGEX)) {
                throw new IllegalArgumentException("\nInvalid email. Must be a valid mail address.");
            }
        }
    }

    public static void validateClientPhone(ClientDTO dto) {
        if (dto.getPhone() != null) {
            if (dto.getPhone() == null || !dto.getPhone().matches(PHONE_REGEX)) {
                throw new IllegalArgumentException("\nPhone number must contain 10 to 12 digits only.");
            }
        }
    }
    
//==============================================Using switch case======================================================================================

//    public boolean isValid(ClientDTO dto){
//    if(dto.getClientFirstName() == null ||  )
//    }
}
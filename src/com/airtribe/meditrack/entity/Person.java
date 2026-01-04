package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.interfaces.Searchable;
import com.airtribe.meditrack.util.Validator;

/**
 * Abstract class representing a person.
 * Implements Searchable for polymorphic search.
 */
public abstract class Person extends MedicalEntity implements Searchable {
    protected String name;
    protected int age;
    protected String gender;
    protected String phone;
    protected String email;

    public Person(long id, String name, int age, String gender, String phone, String email)
            throws InvalidDataException {
        super(id);
        Validator.validateName(name);
        Validator.validateAge(age);
        Validator.validatePhone(phone);
        // Gender validation can be added here or via Enum

        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws InvalidDataException {
        Validator.validateName(name);
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) throws InvalidDataException {
        Validator.validateAge(age);
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) throws InvalidDataException {
        Validator.validatePhone(phone);
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) throws InvalidDataException {
        if (email != null && !email.isEmpty())
            Validator.validateEmail(email);
        this.email = email;
    }

    @Override
    public boolean matches(String query) {
        if (query == null)
            return false;
        String q = query.toLowerCase();
        return String.valueOf(id).equals(q) ||
                (name != null && name.toLowerCase().contains(q)) ||
                (email != null && email.toLowerCase().contains(q)) ||
                (phone != null && phone.contains(q));
    }

    @Override
    public String toString() {
        return super.toString() + ", Name: " + name + ", Age: " + age + ", Gender: " + gender;
    }
}

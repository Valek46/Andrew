package com.example.myapplication;

public class Person {
    private String surname;
    private String name;
    private String patronymic;
    private int age;
    private int clothingSize;

    public Person(String surname, String name, String patronymic, int age, int clothingSize) {
        this.surname = surname;
        this.name = name;
        this.patronymic = patronymic;
        this.age = age;
        this.clothingSize = clothingSize;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPatronymic() {
        return patronymic;
    }

    public void setPatronymic(String patronymic) {
        this.patronymic = patronymic;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getClothingSize() {
        return clothingSize;
    }

    public void setClothingSize(int clothingSize) {
        this.clothingSize = clothingSize;
    }

    public String getFullInfo() {
        return "Фамилия: " + surname + "\n" +
                "Имя: " + name + "\n" +
                "Отчество: " + patronymic + "\n" +
                "Возраст: " + age + "\n" +
                "Размер одежды: " + clothingSize + "\n";
    }

    @Override
    public String toString() {
        return surname + " " + name + " " + patronymic +
                ", возраст: " + age +
                ", размер одежды: " + clothingSize;
    }
}
package com.example.myapplication;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Arrays;
import java.util.Comparator;

public class MainActivity extends Activity {

    private TextView textResult;
    private EditText editSurname;
    private EditText editNewValue;
    private Spinner spinnerField;

    private Person[] people = {
            new Person("Иванов", "Иван", "Иванович", 45, 52),
            new Person("Петров", "Петр", "Петрович", 32, 48),
            new Person("Сидорова", "Анна", "Сергеевна", 41, 46),
            new Person("Кузнецов", "Алексей", "Николаевич", 56, 58),
            new Person("Смирнова", "Ольга", "Викторовна", 28, 44)
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textResult = findViewById(R.id.textResult);
        editSurname = findViewById(R.id.editSurname);
        editNewValue = findViewById(R.id.editNewValue);
        spinnerField = findViewById(R.id.spinnerField);

        Button btnShowInfo = findViewById(R.id.btnShowInfo);
        Button btnEdit = findViewById(R.id.btnEdit);

        String[] fields = {
                "Фамилия",
                "Имя",
                "Отчество",
                "Возраст",
                "Размер одежды"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                fields
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerField.setAdapter(adapter);

        btnShowInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showAlgorithmResults();
            }
        });

        btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                searchAndEditPerson();
            }
        });
    }

    private void showAlgorithmResults() {
        StringBuilder result = new StringBuilder();

        result.append("Исходный массив людей:\n");
        result.append(getPeopleInfo());

        Person maxPerson = findPersonWithMaxClothingSize();

        result.append("\nЧеловек с самым большим размером одежды:\n");
        result.append(maxPerson.getFullInfo());

        double averageSize = calculateAverageSizeForPeopleOlderThan40();

        result.append("\nСредний размер одежды для людей старше 40 лет:\n");
        result.append(averageSize).append("\n");

        sortPeopleByClothingSize();

        result.append("\nМассив после сортировки по возрастанию размера одежды:\n");
        result.append(getPeopleInfo());

        textResult.setText(result.toString());
    }

    private Person findPersonWithMaxClothingSize() {
        Person maxPerson = people[0];

        for (int i = 1; i < people.length; i++) {
            if (people[i].getClothingSize() > maxPerson.getClothingSize()) {
                maxPerson = people[i];
            }
        }

        return maxPerson;
    }

    private double calculateAverageSizeForPeopleOlderThan40() {
        int sum = 0;
        int count = 0;

        for (Person person : people) {
            if (person.getAge() > 40) {
                sum += person.getClothingSize();
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return (double) sum / count;
    }

    private void sortPeopleByClothingSize() {
        Arrays.sort(people, new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                return Integer.compare(p1.getClothingSize(), p2.getClothingSize());
            }
        });
    }

    private Person findPersonBySurname(String surname) {
        for (Person person : people) {
            if (person.getSurname().equalsIgnoreCase(surname)) {
                return person;
            }
        }

        return null;
    }

    private void searchAndEditPerson() {
        String surname = editSurname.getText().toString().trim();
        String newValue = editNewValue.getText().toString().trim();
        String selectedField = spinnerField.getSelectedItem().toString();

        if (surname.isEmpty()) {
            Toast.makeText(this, "Введите фамилию", Toast.LENGTH_SHORT).show();
            return;
        }

        if (newValue.isEmpty()) {
            Toast.makeText(this, "Введите новое значение", Toast.LENGTH_SHORT).show();
            return;
        }

        Person foundPerson = findPersonBySurname(surname);

        if (foundPerson == null) {
            textResult.setText("Человек с фамилией \"" + surname + "\" не найден.");
            return;
        }

        try {
            editPersonField(foundPerson, selectedField, newValue);

            textResult.setText(
                    "Информация о человеке после редактирования:\n\n" +
                            foundPerson.getFullInfo()
            );

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Для возраста и размера одежды нужно ввести число", Toast.LENGTH_SHORT).show();
        }
    }

    private void editPersonField(Person person, String field, String newValue) {
        switch (field) {
            case "Фамилия":
                person.setSurname(newValue);
                break;

            case "Имя":
                person.setName(newValue);
                break;

            case "Отчество":
                person.setPatronymic(newValue);
                break;

            case "Возраст":
                person.setAge(Integer.parseInt(newValue));
                break;

            case "Размер одежды":
                person.setClothingSize(Integer.parseInt(newValue));
                break;
        }
    }

    private String getPeopleInfo() {
        StringBuilder result = new StringBuilder();

        for (Person person : people) {
            result.append(person.toString()).append("\n");
        }

        return result.toString();
    }
}
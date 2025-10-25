package ru.netology.services;

public class FreelanceService {
    public int calculate(int income, int expenses, int threshold) {
        int count = 0; // счётчик месяцев отдыха
        int money = 0; // количество денег на счету
        for (int month = 0; month < 12; month++) {
            if (money >= threshold) { // можем ли отдыхать?
                count++; // увеличиваем счётчик месяцев отдыха
                money = money - expenses; // вычитаем обязательные траты
                money = money / 3; // уменьшаем остаток в три раза
            } else {
                money = money + income - expenses; // работаем: доход минус траты
            }
        }
        return count;
    }
}
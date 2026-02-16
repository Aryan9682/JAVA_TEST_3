package com.test3;

public class Main2{
    public static void main(String[] args){

        PersonalDiary diary = new PersonalDiary();
        String fileName = "my_diary.txt";

        diary.writeNote(fileName,"Entry 1: Today I started learning Java File I/O.");
        diary.writeNote(fileName,"Entry 2: It was a bit confusing, but I'm getting the hang of it.");
        diary.writeNote(fileName,"Entry 3: I successfully created and copied a file!");

        diary.createBackup("my_diary.txt","diary_backup.txt");
    }
}

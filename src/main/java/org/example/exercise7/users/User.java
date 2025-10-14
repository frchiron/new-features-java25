package org.example.exercise7.users;

import java.time.LocalDate;

record User(int id, String name, LocalDate birthDate) {}
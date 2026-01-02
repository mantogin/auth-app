package ru.mantogin.auth.app;

import java.util.UUID;

public record User(String login, String password, String email) {}
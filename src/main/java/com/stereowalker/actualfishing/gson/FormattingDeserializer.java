package com.stereowalker.actualfishing.gson;

import java.lang.reflect.Type;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;

import net.minecraft.ChatFormatting;


public class FormattingDeserializer implements JsonDeserializer<ChatFormatting> {

    @Override
    public ChatFormatting deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        return byName(json.getAsString());
    }

    /** ChatFormatting.getByName was removed in 26.x; look the constant up by its enum name (null if unknown, as before). */
    public static ChatFormatting byName(String name) {
        try {
            return ChatFormatting.valueOf(name.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}

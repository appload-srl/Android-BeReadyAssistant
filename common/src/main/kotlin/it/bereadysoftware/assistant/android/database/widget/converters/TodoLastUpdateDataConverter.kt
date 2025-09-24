package it.bereadysoftware.assistant.android.database.widget.converters

import androidx.room.TypeConverter
import it.bereadysoftware.assistant.android.common.util.kotlinJsonMapper
import it.bereadysoftware.assistant.android.database.widget.TodoWidgetEntity

class TodoLastUpdateDataConverter {
    @TypeConverter
    fun fromJson(value: String?): TodoWidgetEntity.LastUpdateData? {
        return value?.let { kotlinJsonMapper.decodeFromString<TodoWidgetEntity.LastUpdateData>(it) }
    }

    @TypeConverter
    fun toJson(data: TodoWidgetEntity.LastUpdateData?): String? {
        return data?.let { kotlinJsonMapper.encodeToString(it) }
    }
}

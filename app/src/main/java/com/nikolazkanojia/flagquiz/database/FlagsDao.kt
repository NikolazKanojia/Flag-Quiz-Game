package com.nikolazkanojia.flagquiz.database

import android.database.sqlite.SQLiteDatabase
import com.nikolazkanojia.flagquiz.model.FlagsModel
import com.techmania.flagquizwithsqlitedemo.DatabaseCopyHelper

class FlagsDao {


    fun getRandomTenRecords(helper: DatabaseCopyHelper): ArrayList<FlagsModel> {


        val recordlist = ArrayList<FlagsModel>()
        val database: SQLiteDatabase = helper.writableDatabase
        val cursor = database.rawQuery("SELECT * FROM  flags Order BY RANDOM() LIMIT 10", null)

        val idIndex = cursor.getColumnIndex("flag_id")
        val countryNameIndex = cursor.getColumnIndex("country_name")
        val flagsNameIndex = cursor.getColumnIndex("flag_name")


        while (cursor.moveToNext()) {
            val record = FlagsModel(
                cursor.getInt(idIndex),
                cursor.getString(countryNameIndex),
                cursor.getString(flagsNameIndex)
            )

            recordlist.add(record)
        }
        cursor.close()

        return recordlist
    }

    fun getRandomThreeRecord(helper: DatabaseCopyHelper,id: Int): ArrayList<FlagsModel> {


        val recordlist = ArrayList<FlagsModel>()
        val database: SQLiteDatabase = helper.writableDatabase
        val cursor = database.rawQuery("SELECT * FROM  flags WHERE flag_id !=? Order BY RANDOM() LIMIT 3", arrayOf(id.toString()))

        val idIndex = cursor.getColumnIndex("flag_id")
        val countryNameIndex = cursor.getColumnIndex("country_name")
        val flagsNameIndex = cursor.getColumnIndex("flag_name")


        while (cursor.moveToNext()) {
            val record = FlagsModel(
                cursor.getInt(idIndex),
                cursor.getString(countryNameIndex),
                cursor.getString(flagsNameIndex)
            )

            recordlist.add(record)
        }
        cursor.close()

        return recordlist
    }

}
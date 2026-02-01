package com.example.lib

import java.util.ArrayList

fun main() {
    //opgave1()
    //opgave2()
    //opgave3()
    //opgave4()
    //opgave5()
    //opgave6()
    //opgave7()
    opgave8()
}

// OPGAVE 1
fun opgave1(){
    isVoteEligible(readln().toInt()) { age -> "You are Eligible to vote"}
}

fun isVoteEligible(age: Int, voteEligibleCheck: (String) -> String) {
    if(age>=18) {
        println(voteEligibleCheck(age.toString()))
        return
    }
    println("You are not eligible to vote")
}

// OPGAVE 2
fun opgave2(){
    val max : Int = getMax(1,18,8);

    val min : Int = getMin(1,18,-8);

    println(max); //18
    println(min); //-8
}

fun getMax(vararg numbers: Int): Int {
    return numbers.max()
}
fun getMin(vararg numbers: Int): Int {
    return numbers.min()
}

// OPGAVE 3
fun opgave3(){
    var numbers: MutableList<Int> = mutableListOf(1,5,7,23,347,3,23,2)
    println(calculateAverage(numbers))
}
fun calculateAverage(list: MutableList<Int>): Double {
    return list.average()
}

// OPGAVE 4
fun opgave4(){
    var userCPRnumber: String = readln()
    println(isCPRnumberValid(userCPRnumber))

}
fun isCPRnumberValid(CPRnumber: String): Boolean {
        val cpr = CPRnumber.replace("-","")

    return when{
        cpr.any() {it.isLetter()} -> false
        cpr.length != 10 -> false
        cpr.substring(0,2).toInt() !in 1..31 -> false
        cpr.substring(2,4).toInt() !in 1..12 -> false
        else -> true
    }
}

// OPGAVE 5
fun opgave5(){
    for (i in 1..100){
        val fizzbuzz = when{
            i%15 == 0 -> "FizzBuzz"
            i%3 == 0 -> "Fizz"
            i%5 == 0 -> "Buzz"
            else -> i.toString()
        }
            println(fizzbuzz)
    }
}

// OPGAVE 6
fun opgave6(){
    val input = readln()
    val fullname = input.split(" ")
    var firstname = fullname[0]
    var middlename = fullname[1]
    var lastname = fullname[2]
    println("${firstname[0]}. ${middlename[0]}. $lastname")
}

// OPGAVE 7
fun opgave7(){
    val score = readln().toInt()
    val grade = when{
        score in 90..100 -> "A"
        score in 80..89 -> "B"
        score in 70..79 -> "C"
        score in 60..69 -> "D"
        score < 60 -> "F"
        else -> "Invalid score"
    }
    println(grade)
}

// OPGAVE 8
fun opgave8(){
    val listOfWords: MutableList<String> = mutableListOf("Pænt", "Goddag", "Til", "Navn")
    println(filterWordsByLength(listOfWords, 4))
}
fun filterWordsByLength(list: MutableList<String>, minLength: Int ):List<String>{
    return list.filter { it.length >= minLength }
}
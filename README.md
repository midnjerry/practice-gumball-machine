# practice-gumball-machine

## Overview
Use OOP principles to design a Gumball Machine

## Requirements

This is an open-ended problem so you can design it however you wish.  However, here are minimal requirements:

* You need to insert a quarter.
* You need to crank to purchase
* Machine should release item
* Gumball machine should be smart and deny crank if inventory is empty.
* Inventory items are identified by `Long` id and should be randomly selected.

## Testing

This project has been enabled with Junit5.  Your goal is to reach 100% test coverage

## Learning Objectives
* Object-Oriented Programming
* Setting up DTOs (Data Transfer Objects)
* Unit Testing
* Using Mockito to test dependencies

## Notes

A object-oriented class can be defined into two components:
* State
* Actions

### State
State represents the current state of the object you created.  This is saved using field variables.  For example, if you
created a game where you kill monsters, you would need to track how much hit points each monster has.

### Actions
These represent actions that the object can do.  So if you had a monster class, one of its actions could be `attack()`  Actions
are represented as methods - and should have names that start with verbs like `getColor`, or `calculateSum`

As you design this Gumball Machine think about what state you should track with field variables and what actions need to be executed with methods.


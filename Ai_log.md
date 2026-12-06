# AI_LOG.md

## Student Information
- Lab: Lab05 - RPG Character Interfaces
- Date: 06 December 2026

## AI Assistance Summary

### 1. Interface Design Review
Used AI to review and verify the RPG interface design based on the previous lab specification.

Interfaces reviewed:
- RPGCharacter
- Warrior
- Mage
- Accessory
- Ring
- Bracelet

### 2. Class Implementation Guidance
Used AI to help implement concrete classes from the designed interfaces.

Implemented classes:
- Knight implements Warrior
- Wizard implements Mage
- AttackRing implements Ring
- SwiftBracelet implements Bracelet

Suggested instance variables:
- name
- hp
- atk
- def
- magic
- speed
- level
- guarding

### 3. Constructor Design
Used AI to simplify character constructors by assigning default stats based on character class.

Example:

```java
public Wizard(String name) {
    this.name = name;
    this.hp = 100;
    this.atk = 10;
    this.def = 5;
    this.magic = 30;
    this.speed = 15;
    this.level = 1;
}
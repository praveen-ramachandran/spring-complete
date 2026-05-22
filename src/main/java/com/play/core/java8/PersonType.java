package com.play.core.java8;

import java.util.List;
    public class PersonType {
        private String name;
        private List<String> phoneNumbers;
        private String concatenatedPhoneNumbers;

        public PersonType(String name, List<String> phoneNumbers) {
            this.name = name;
            this.phoneNumbers = phoneNumbers;
            this.concatenatedPhoneNumbers = ""; // Initialize with empty string
        }

        public PersonType(String name, String concatenatedPhoneNumbers) {
            this.name = name;
            this.concatenatedPhoneNumbers = concatenatedPhoneNumbers;
        }

        public String getName() {
            return name;
        }

        public List<String> getPhoneNumbers() {
            return phoneNumbers;
        }

        public String getConcatenatedPhoneNumbers() {
            return concatenatedPhoneNumbers;
        }

        @Override
        public String toString() {
            return "Person{" +
                    "name='" + name + '\'' +
                    ", concatenatedPhoneNumbers='" + concatenatedPhoneNumbers + '\'' +
                    '}';
        }
    }



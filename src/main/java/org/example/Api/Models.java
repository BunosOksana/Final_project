package org.example.Api;

public class Models {

    public static class UserRegisterRequest {
        private String email;
        private String password;
        private String submitPassword;

        public UserRegisterRequest(String email, String password, String submitPassword) {
            this.email = email;
            this.password = password;
            this.submitPassword = submitPassword;
        }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public String getSubmitPassword() { return submitPassword; }
       }

    public static class CreateAdvertismentRequest {
        private String name;
        private String category;
        private String condition;
        private String city;
        private String description;
        private int price;

        public CreateAdvertismentRequest(String name, String category, String condition,
                                         String city, String description, int price) {
            this.name = name;
            this.category = category;
            this.condition = condition;
            this.city = city;
            this.description = description;
            this.price = price;
        }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }
        public String getCondition() { return condition; }
        public void setCondition(String condition) { this.condition = condition; }
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public int getPrice() { return price; }
        public void setPrice(int price) { this.price = price; }
    }
}

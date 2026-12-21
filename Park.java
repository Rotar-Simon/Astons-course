package org.example;

public class Park {
    public static class Attraction{
        public int id;
        public String name;
        public String timeOfWork;
        public int price;

        public Attraction(int id, String name, String timeOfWork, int price){
            this.id = id;
            this.name = name;
            this.timeOfWork = timeOfWork;
            this.price = price;
        }
        public void info(){
            System.out.println("ID: " + this.id + "; Имя: " + this.name + "; Время работы: " + this.timeOfWork + "; Цена: " + this.price);
        }
    }
    public static void main(String[] args){
        Attraction attraction1 = new Attraction(21, "American express", "from 10 am until 10 pm", 20);
        attraction1.info();
    }
}


/**
 * Observer Design Pattern
 * One-to-many dependency (Publisher-Subscriber).
 */

import java.util.*;

interface Observer {
    void update(float temperature);
}

class WeatherStation {
    private List<Observer> observers = new ArrayList<>();
    private float temperature;

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void setTemperature(float temp) {
        this.temperature = temp;
        notifyObservers();
    }

    private void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(temperature);
        }
    }
}

class PhoneDisplay implements Observer {
    public void update(float temperature) {
        System.out.println("Phone: Temperature is " + temperature);
    }
}

class TVDisplay implements Observer {
    public void update(float temperature) {
        System.out.println("TV: Temperature is " + temperature);
    }
}

public class ObserverPattern {
    public static void main(String[] args) {
        // Usage
        WeatherStation station = new WeatherStation();
        station.addObserver(new PhoneDisplay());
        station.addObserver(new TVDisplay());

        station.setTemperature(25.5f);
        // Both displays updated
    }
}
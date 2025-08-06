/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ex3_sarun_65050675_2;

/**
 *
 * @author Panuw
 */
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class ScoreSubscriber implements PropertyChangeListener {
    private String name;

    public ScoreSubscriber(String name) {
        this.name = name;
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if ("scoreLine".equals(evt.getPropertyName())) {
            System.out.println(name + " live result: " + evt.getNewValue());
        }
    }
}

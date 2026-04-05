package com.example.viewmodellivedatademoenrichi;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;

public class CounterViewModel extends ViewModel {

    private final SavedStateHandle savedStateHandle;
    private final MutableLiveData<Integer> countLiveData = new MutableLiveData<>();
    private static final String COUNT_KEY = "count";

    public CounterViewModel(SavedStateHandle handle) {
        this.savedStateHandle = handle;
        // Restauration depuis SavedStateHandle ou 0 par défaut
        Integer savedCount = savedStateHandle.get(COUNT_KEY);
        countLiveData.setValue(savedCount != null ? savedCount : 0);
    }

    public LiveData<Integer> getCount() {
        return countLiveData;
    }

    public void increment() {
        updateCount(1);
    }

    public void decrement() {
        updateCount(-1);
    }

    public void reset() {
        countLiveData.setValue(0);
        savedStateHandle.set(COUNT_KEY, 0);
    }

    private void updateCount(int delta) {
        Integer current = countLiveData.getValue();
        if (current != null) {
            int newValue = current + delta;
            countLiveData.setValue(newValue);
            savedStateHandle.set(COUNT_KEY, newValue);
        }
    }

    // Bonus : Mise à jour depuis un thread d'arrière-plan
    public void incrementFromBackground() {
        new Thread(() -> {
            try {
                Thread.sleep(1000); // Simule un délai
                Integer current = countLiveData.getValue();
                if (current != null) {
                    countLiveData.postValue(current + 1);
                    // Note: savedStateHandle.set doit être appelé sur le thread principal ou via postValue si supporté, 
                    // mais ici on simplifie pour la démo.
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
}

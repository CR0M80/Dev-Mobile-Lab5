```markdown
# 📋 ConverterTabsJava — By SAAD

Application Android démontrant l'utilisation des **onglets avec fragments**, la navigation par ViewPager2 et la conversion d'unités en temps réel.

---

## 📽️ Démonstration



https://github.com/user-attachments/assets/0cfe469c-7b85-49d3-bfec-ee11a3edde66


---

# 🖼️ Interface — `res/layout/activity_main.xml`

## 🎯 Structure principale

```xml
<LinearLayout orientation="vertical">
    <!-- Barre d'onglets -->
    <!-- Conteneur de fragments -->
</LinearLayout>
```

### 🗂️ Barre d'onglets

```xml
<com.google.android.material.tabs.TabLayout
    android:id="@+id/tabLayout"/>

<androidx.viewpager2.widget.ViewPager2
    android:id="@+id/viewPager"/>
```

| Composant       | Rôle                                         |
| --------------- | -------------------------------------------- |
| `TabLayout`     | Affiche les onglets en haut de l'écran       |
| `ViewPager2`    | Gère le glissement entre les fragments       |
| `TabLayoutMediator` | Synchronise les titres avec les pages    |

---

# 🖼️ Interface — `fragment_temp.xml`

### 🌡️ Spinner + saisie + résultat

```xml
<Spinner android:id="@+id/spinnerTemp"/>

<EditText android:id="@+id/etTempInput"/>

<Button android:id="@+id/btnTempConvert"/>

<TextView android:id="@+id/tvTempResult"/>
```

👉 Sélection de direction, saisie de valeur, affichage du résultat.

---

# 🖼️ Interface — `fragment_distance.xml`

### 📏 Spinner + saisie + résultat

```xml
<Spinner android:id="@+id/spinnerDist"/>

<EditText android:id="@+id/etDistInput"/>

<Button android:id="@+id/btnDistConvert"/>

<TextView android:id="@+id/tvDistResult"/>
```

👉 Même structure que le fragment température, unités différentes.

---

# ☕ Logique — `MainActivity.java`

## 🗂️ Initialisation des onglets

```java
viewPager.setAdapter(new ViewPagerAdapter(this));

new TabLayoutMediator(tabLayout, viewPager, (tab, position) ->
    tab.setText(position == 0 ? "Temperature" : "Distance")
).attach();
```

| Méthode               | Rôle                                      |
| --------------------- | ----------------------------------------- |
| `setAdapter()`        | Lie le ViewPager à son adaptateur         |
| `TabLayoutMediator`   | Associe chaque onglet à une page          |
| `confirmerQuitter()`  | Affiche une boîte de dialogue avant fermeture |

---

## 🚪 Gestion du bouton Retour

```java
getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
    @Override
    public void handleOnBackPressed() {
        confirmerQuitter();
    }
});
```

👉 Interception moderne du bouton Retour via `OnBackPressedDispatcher`.

---

## 🍔 Menu Quitter

```java
menu.add(0, 1, 0, "Quitter");
```

👉 Menu simple ajouté sans fichier XML séparé.

---

# ☕ Logique — `ViewPagerAdapter.java`

## 🔄 Gestion des fragments

```java
public Fragment createFragment(int position) {
    return position == 0 ? new TempFragment() : new DistanceFragment();
}
```

| Méthode          | Rôle                                   |
| ---------------- | -------------------------------------- |
| `createFragment()` | Retourne le fragment selon l'onglet  |
| `getItemCount()` | Indique le nombre total d'onglets (2)  |

---

# ☕ Logique — `TempFragment.java`

## 🌡️ Conversion de température

```java
if (spinner.getSelectedItemPosition() == 0) {
    res   = (val * 1.8) + 32;   // Celsius → Fahrenheit
    unite = " °F";
} else {
    res   = (val - 32) / 1.8;   // Fahrenheit → Celsius
    unite = " °C";
}
```

👉 Formule appliquée selon la direction choisie dans le Spinner.

---

# ☕ Logique — `DistanceFragment.java`

## 📏 Conversion de distance

```java
private static final double KM_TO_MILES = 0.621371;

if (spinner.getSelectedItemPosition() == 0) {
    res   = val * KM_TO_MILES;   // Km → Miles
    unite = " mi";
} else {
    res   = val / KM_TO_MILES;   // Miles → Km
    unite = " km";
}
```

👉 Constante nommée pour la lisibilité et la maintenabilité.

---

# 🧠 Fonctionnement global

### 🔁 Flux utilisateur

| Action                  | Résultat                              |
| ----------------------- | ------------------------------------- |
| App lancement           | Onglet Température affiché            |
| Glissement ou clic onglet | Fragment Distance affiché           |
| Saisie + Convertir      | Résultat affiché avec unité           |
| Saisie vide             | Toast d'avertissement                 |
| Bouton Retour / Quitter | Boîte de confirmation avant fermeture |

---

# 📚 Concepts clés

| Concept              | Explication                                  |
| -------------------- | -------------------------------------------- |
| Fragment             | Composant UI réutilisable par onglet         |
| ViewPager2           | Navigation par glissement entre fragments    |
| TabLayout            | Barre d'onglets cliquable                    |
| TabLayoutMediator    | Synchronisation onglets / pages              |
| FragmentStateAdapter | Fournit les fragments au ViewPager2          |
| OnBackPressedDispatcher | Gestion moderne du bouton Retour          |
| Spinner              | Liste déroulante pour choisir la direction   |

---

*Projet réalisé dans le cadre d'un apprentissage Android — SAAD* 🚀
```

package com.example.veritabaniornek

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var veritabani: Veritabani

    private lateinit var editTextId: TextInputEditText
    private lateinit var editTextAd: TextInputEditText
    private lateinit var editTextSoyad: TextInputEditText
    private lateinit var editTextYas: TextInputEditText
    private lateinit var editTextSehir: TextInputEditText
    private lateinit var textViewSonuc: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        veritabani = Veritabani(this)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        editTextId = findViewById(R.id.editTextId)
        editTextAd = findViewById(R.id.editTextAd)
        editTextSoyad = findViewById(R.id.editTextSoyad)
        editTextYas = findViewById(R.id.editTextYas)
        editTextSehir = findViewById(R.id.editTextSehir)
        textViewSonuc = findViewById(R.id.textViewSonuc)

        val buttonEkle = findViewById<MaterialButton>(R.id.buttonEkle)
        val buttonGoster = findViewById<MaterialButton>(R.id.buttonGoster)
        val buttonSil = findViewById<MaterialButton>(R.id.buttonSil)
        val buttonGuncelle = findViewById<MaterialButton>(R.id.buttonGuncelle)

        buttonEkle.setOnClickListener {
            val ad = editTextAd.text.toString()
            val soyad = editTextSoyad.text.toString()
            val yas = editTextYas.text.toString()
            val sehir = editTextSehir.text.toString()

            val basarili = veritabani.kayitEkle(ad, soyad, yas, sehir)

            if (basarili) {
                mesajGoster("Kayıt eklendi.")
                alanlariTemizle()
                textViewSonuc.text = veritabani.kayitlariGetir()
            } else {
                mesajGoster("Kayıt eklenemedi. Ad boş olamaz.")
            }
        }

        buttonGoster.setOnClickListener {
            textViewSonuc.text = veritabani.kayitlariGetir()
        }

        buttonSil.setOnClickListener {
            val id = editTextId.text.toString()

            val silinenKayitSayisi = veritabani.kayitSil(id)

            if (silinenKayitSayisi > 0) {
                mesajGoster("Kayıt silindi.")
                alanlariTemizle()
                textViewSonuc.text = veritabani.kayitlariGetir()
            } else {
                mesajGoster("Silinecek kayıt bulunamadı. Geçerli ID gir.")
            }
        }

        buttonGuncelle.setOnClickListener {
            val id = editTextId.text.toString()
            val ad = editTextAd.text.toString()
            val soyad = editTextSoyad.text.toString()
            val yas = editTextYas.text.toString()
            val sehir = editTextSehir.text.toString()

            val guncellenenKayitSayisi = veritabani.kayitGuncelle(
                id,
                ad,
                soyad,
                yas,
                sehir
            )

            if (guncellenenKayitSayisi > 0) {
                mesajGoster("Kayıt güncellendi.")
                alanlariTemizle()
                textViewSonuc.text = veritabani.kayitlariGetir()
            } else {
                mesajGoster("Güncellenecek kayıt bulunamadı. Geçerli ID gir.")
            }
        }
    }

    private fun alanlariTemizle() {
        editTextId.text?.clear()
        editTextAd.text?.clear()
        editTextSoyad.text?.clear()
        editTextYas.text?.clear()
        editTextSehir.text?.clear()
    }

    private fun mesajGoster(mesaj: String) {
        Toast.makeText(this, mesaj, Toast.LENGTH_SHORT).show()
    }
}
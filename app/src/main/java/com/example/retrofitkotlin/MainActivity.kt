package com.example.retrofitkotlin
import android.app.ProgressDialog
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.bumptech.glide.Glide
import com.example.retrofitkotlin.databinding.ActivityMainBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    // Declare binding variable
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate the layout using ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        getData() // Fetch data

        binding.btnnewmeme.setOnClickListener {
            getData()
        }
    }

    private fun getData() {
        // progress dialog is dismiss
        val progressDialog = ProgressDialog(this)
        progressDialog.setMessage("Please wait while data is fetched")
        progressDialog.show()

        RetrofitInstance.apiInterfce.getData().enqueue(object : Callback<responseDataClass?> {
            override fun onResponse(
                call: Call<responseDataClass?>,
                response: Response<responseDataClass?>
            ) {
                binding.memetitle.text=response.body()?.title
                binding.memeAuthor.text=response.body()?.author
                Glide.with(this@MainActivity).load(response.body()?.url).into(binding.memeImage)
                progressDialog.dismiss()
                // Handle the response here
            }

            override fun onFailure(call: Call<responseDataClass?>, t: Throwable) {
                Toast.makeText(this@MainActivity, "t.localizedMessage", Toast.LENGTH_SHORT).show()
                progressDialog.dismiss()
            }
        })
    }
}

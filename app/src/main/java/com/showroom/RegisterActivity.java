package com.showroom;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
import java.util.HashMap;

public class RegisterActivity extends AppCompatActivity {

    EditText name, email, username, password;
    Button registerBtn;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        registerBtn = findViewById(R.id.registerBtn);

        auth = FirebaseAuth.getInstance();

        registerBtn.setOnClickListener(v -> {
            String Name = name.getText().toString();
            String Email = email.getText().toString();
            String User = username.getText().toString();
            String Pass = password.getText().toString();

            if (Name.isEmpty() || Email.isEmpty() || User.isEmpty() || Pass.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            auth.createUserWithEmailAndPassword(Email, Pass).addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("name", Name);
                    map.put("username", User);
                    map.put("email", Email);

                    FirebaseDatabase.getInstance().getReference("Users")
                            .child(auth.getCurrentUser().getUid())
                            .setValue(map);

                    Toast.makeText(this, "Registered Successfully", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                    finish();
                } else {
                    Toast.makeText(this, "Registration Failed", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
}

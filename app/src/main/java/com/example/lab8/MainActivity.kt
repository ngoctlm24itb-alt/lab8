package com.example.lab8

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Mynavigation()
        }
    }
}

// 1. Quản lý danh sách các trang
sealed class Screen(val rout: String) {
    object Home : Screen("home")
    object Signin : Screen("signin")
    object Signup : Screen("signup")
}

// 2. Chuyển đổi giữa các trang
@Composable
fun Mynavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.Signin.rout
    ) {
        composable(route = Screen.Signin.rout) { SignInScreen(navController) }
        composable(route = Screen.Signup.rout) { SignUpScreen(navController) }
        composable(route = Screen.Home.rout) { HomeScreen(navController) }
    }
}

// 3. GIAO DIỆN ĐĂNG NHẬP (TIỆM PIZZA)
@Composable
fun SignInScreen(navController: NavHostController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context = LocalContext.current
    val firebaseAuth = FirebaseAuth.getInstance()
    val redColor = Color(0xFFC60020)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDFBF7)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.pizza_bg),
            contentDescription = "Pizza Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .clip(RoundedCornerShape(bottomStart = 50.dp, bottomEnd = 50.dp))
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row {
            Text(text = "Welcome Back ", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Text(text = "PIZZERIA!", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = redColor)
        }

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email", color = redColor) },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = redColor,
                unfocusedBorderColor = redColor
            ),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password", color = redColor) },
            visualTransformation = PasswordVisualTransformation(),
            trailingIcon = {
                Icon(imageVector = Icons.Default.Lock, contentDescription = "Lock", tint = redColor)
            },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = redColor,
                unfocusedBorderColor = redColor
            ),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                if (email.isNotEmpty() && password.isNotEmpty()) {
                    firebaseAuth.signInWithEmailAndPassword(email.trim(), password)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                Toast.makeText(context, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show()
                                navController.navigate(Screen.Home.rout)
                            } else {
                                Toast.makeText(context, "Lỗi: " + task.exception?.message, Toast.LENGTH_SHORT).show()
                            }
                        }
                } else {
                    Toast.makeText(context, "Không được để trống!", Toast.LENGTH_SHORT).show()
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = redColor),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp).height(50.dp)
        ) {
            Text(text = "Sign In", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "Is it first for you? ", color = Color.Gray)
            Text(
                text = "Sign Up now!",
                color = redColor,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { navController.navigate(Screen.Signup.rout) }
            )
        }
    }
}

// 4. GIAO DIỆN ĐĂNG KÝ
@Composable
fun SignUpScreen(navController: NavHostController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context = LocalContext.current
    val firebaseAuth = FirebaseAuth.getInstance()
    val redColor = Color(0xFFC60020)

    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp).background(Color(0xFFFDFBF7)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "TẠO TÀI KHOẢN MỚI", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = redColor)
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Nhập Email") },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Nhập Password") },
            visualTransformation = PasswordVisualTransformation(),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                if (email.isNotEmpty() && password.isNotEmpty()) {
                    firebaseAuth.createUserWithEmailAndPassword(email.trim(), password)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                Toast.makeText(context, "Đăng ký thành công!", Toast.LENGTH_SHORT).show()
                                navController.popBackStack()
                            } else {
                                Toast.makeText(context, "Lỗi: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                            }
                        }
                } else {
                    Toast.makeText(context, "Vui lòng điền đủ thông tin!", Toast.LENGTH_SHORT).show()
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = redColor),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text(text = "ĐĂNG KÝ", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(16.dp))
        TextButton(onClick = { navController.popBackStack() }) {
            Text(text = "Đã có tài khoản? Quay lại đăng nhập", color = Color.Gray)
        }
    }
}

// 5. MÀN HÌNH CHÍNH (MENU PIZZA XỊN XÒ)
@Composable
fun HomeScreen(navController: NavHostController) {
    val firebaseAuth = FirebaseAuth.getInstance()
    val userEmail = firebaseAuth.currentUser?.email ?: "Khách"
    val redColor = Color(0xFFC60020)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDFBF7))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = "Xin chào,", fontSize = 14.sp, color = Color.Gray)
                Text(text = userEmail.split("@")[0], fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
            IconButton(onClick = {
                firebaseAuth.signOut()
                navController.navigate(Screen.Signin.rout) {
                    popUpTo(Screen.Home.rout) { inclusive = true }
                }
            }) {
                Icon(imageVector = Icons.Default.ExitToApp, contentDescription = "Logout", tint = redColor)
            }
        }

        Text(
            text = "Thực đơn hôm nay 🍕",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            PizzaItem("Pizza Hải Sản", "199.000đ", R.drawable.pizza_bg)
            Spacer(modifier = Modifier.height(16.dp))
            PizzaItem("Pizza Thập Cẩm", "159.000đ", R.drawable.pizza_bg)
            Spacer(modifier = Modifier.height(16.dp))
            PizzaItem("Pizza Phô Mai", "129.000đ", R.drawable.pizza_bg)
            Spacer(modifier = Modifier.height(16.dp))
            PizzaItem("Pizza Xúc Xích", "149.000đ", R.drawable.pizza_bg)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun PizzaItem(name: String, price: String, imageRes: Int) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(text = price, color = Color(0xFFC60020), fontWeight = FontWeight.Bold)
                Text(text = "Giao hàng trong 30p", fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}
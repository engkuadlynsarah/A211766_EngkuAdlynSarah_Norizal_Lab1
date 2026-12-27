package com.example.a211766_norizal_lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a211766_norizal_lab1.R

private val Green = Color(0xFF387E68)
private val Sage = Color(0xFF8CBF9B)
private val Cream = Color(0xFFFFF9EC)
private val Mint = Color(0xFFDBEFD8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudySproutHome()
        }
    }
}

@Composable
fun StudySproutHome() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Sage,
                        Color(0xFF5AA58B),
                        Green
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {

            // Top menu and points
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "☰",
                    fontSize = 28.sp,
                    color = Cream
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "✦ 300",
                        fontSize = 19.sp,
                        color = Cream,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.width(15.dp))

                    Text(
                        text = "🌱",
                        fontSize = 28.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "StudySprout",
                fontSize = 29.sp,
                fontWeight = FontWeight.Bold,
                color = Cream
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "🌿  Study Session  ›",
                fontSize = 17.sp,
                color = Cream
            )

            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color.White.copy(alpha = 0.18f),
                        RoundedCornerShape(18.dp)
                    )
                    .padding(16.dp)
            ) {
                Text(
                    text = "Today's goal: Stay focused!",
                    fontSize = 16.sp,
                    color = Cream
                )
            }

            // Actual tree illustration
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(
                        id = R.drawable.studysprout_tree
                    ),
                    contentDescription = "Growing plant in a terrarium",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(310.dp)
                )
            }

            // Focus timer
            Text(
                text = "10:00",
                fontSize = 72.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Red,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Text(
                text = "FOCUS TIME",
                fontSize = 12.sp,
                color = Mint,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Static Start Focus button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(65.dp)
                    .background(
                        Cream,
                        RoundedCornerShape(50.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🌱  Start Focus",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = Green
                )
            }

            Spacer(modifier = Modifier.height(26.dp))

            // Bottom navigation
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                NavItem("🌱", "Focus")
                NavItem("▥", "Statistics")
                NavItem("♧", "Plants")
                NavItem("⚙", "Settings")
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun NavItem(symbol: String, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = symbol,
            fontSize = 24.sp,
            color = Cream
        )

        Spacer(modifier = Modifier.height(5.dp))

        Text(
            text = label,
            fontSize = 11.sp,
            color = Cream
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudySproutPreview() {
    StudySproutHome()
}
package com.legalbusiness.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LegalBusinessApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LegalBusinessApp() {
    var selected by remember { mutableStateOf("نمای کلی") }
    val sections = listOf("نمای کلی", "قراردادها", "پرونده‌ها", "اشخاص", "تعهدات", "اسناد", "بانک قوانین")
    MaterialTheme {
        Scaffold(
            topBar = {
                TopAppBar(title = { Text("Legal Business") })
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text("سامانه مدیریت حقوقی سازمان", style = MaterialTheme.typography.titleMedium)
                    Text("نسخه آغازین — اطلاعات نمایشی", style = MaterialTheme.typography.bodySmall)
                }
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        sections.take(3).forEach { section ->
                            FilterChip(
                                selected = selected == section,
                                onClick = { selected = section },
                                label = { Text(section) }
                            )
                        }
                    }
                }
                item { Text(selected, style = MaterialTheme.typography.headlineSmall) }
                items(listOf(
                    "۴۸ قرارداد فعال" to "مدیریت و پیگیری قراردادها",
                    "۱۲ پرونده باز" to "پرونده‌های حقوقی سازمان",
                    "۳ سررسید نزدیک" to "تعهدات و مهلت‌های مهم",
                    "۷ مورد در انتظار تأیید" to "گردش کار سازمانی"
                )) { row ->
                    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text(row.first, style = MaterialTheme.typography.titleMedium)
                            Text(row.second, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}

package io.androai.fairshare

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.*
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.unit.*

private val pine = Color(0xFF102E29)
private val leaf = Color(0xFFDCFA83)
private val muted = Color(0xFFB7D0C7)
private val panel = Color(0xFF21443D)
private val paper = Color(0xFFFFFAEA)
private val curve = RoundedCornerShape(20.dp)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = androidx.activity.SystemBarStyle.dark(android.graphics.Color.TRANSPARENT))
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(primary = leaf, onPrimary = pine)) {
                Calculator { message ->
                    val share = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, message)
                    }
                    startActivity(Intent.createChooser(share, "Share split"))
                }
            }
        }
    }
}

@Composable
fun Calculator(share: (String) -> Unit) {
    var input by rememberSaveable { mutableStateOf("") }
    var rate by rememberSaveable { mutableIntStateOf(0) }
    var count by rememberSaveable { mutableIntStateOf(2) }
    val split = Split(toPaise(input), rate, count)
    val focus = LocalFocusManager.current
    val lines = split.shares.map { (n, fee) ->
        "$n " + (if (n == 1) "person" else "people") + " × " + money(fee)
    }
    Box(Modifier.fillMaxSize().background(pine).safeDrawingPadding(), contentAlignment = Alignment.TopCenter) {
        Column(Modifier.widthIn(max = 520.dp).fillMaxWidth().verticalScroll(rememberScrollState())
            .padding(horizontal = 22.dp, vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("÷", Modifier.background(leaf, RoundedCornerShape(13.dp)).padding(horizontal = 10.dp),
                    color = pine, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Text("Fair Share", Modifier.padding(start = 11.dp).weight(1f), fontSize = 26.sp,
                    fontWeight = FontWeight.Bold, color = Color.White)
                TextButton(onClick = { input = ""; count = 2; rate = 0; focus.clearFocus() }) { Text("Reset") }
            }
            Column(Modifier.fillMaxWidth().background(panel, curve).padding(20.dp)) {
                Text("BILL AMOUNT   /   INR", color = muted, fontSize = 12.sp, letterSpacing = 1.4.sp)
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 6.dp)) {
                    Text("₹ ", color = leaf, fontSize = 36.sp)
                    BasicTextField(input, { raw ->
                        val clean = raw.replace(',', '.')
                        if (clean.matches(Regex("[0-9]{0,9}([.][0-9]{0,2})?"))) input = clean
                    }, Modifier.weight(1f).heightIn(min = 48.dp).semantics { contentDescription = "Bill in rupees" },
                        singleLine = true, cursorBrush = SolidColor(leaf),
                        textStyle = TextStyle(color = Color.White, fontSize = if (input.length > 9) 26.sp else 38.sp,
                            fontWeight = FontWeight.Bold),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal, imeAction = ImeAction.Done),
                        keyboardActions = KeyboardActions(onDone = { focus.clearFocus() }),
                        decorationBox = { field ->
                            Box(contentAlignment = Alignment.CenterStart) {
                                if (input.isEmpty()) Text("0.00", color = muted, fontSize = 38.sp)
                                field()
                            }
                        })
                }
            }
            Text("Add a tip", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                for (tip in listOf(0, 5, 10, 15, 20)) {
                    val active = rate == tip
                    Box(Modifier.weight(1f).heightIn(min = 48.dp).clip(RoundedCornerShape(15.dp))
                        .background(if (active) leaf else panel).semantics { selected = active }
                        .clickable(role = Role.Button) { rate = tip; focus.clearFocus() }, Alignment.Center) {
                        Text("$tip%", color = if (active) pine else Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("People", Modifier.weight(1f), color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                Step("−", "Remove person", count > 1) { count--; focus.clearFocus() }
                Box(Modifier.width(62.dp), Alignment.Center) { Text("$count", color = Color.White, fontSize = 22.sp) }
                Step("+", "Add person", count < 99) { count++; focus.clearFocus() }
            }
            Column(Modifier.fillMaxWidth().background(paper, curve).padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(9.dp)) {
                Text(if (split.extra == 0) "PER PERSON" else "EXACT SPLIT", color = pine,
                    letterSpacing = 1.6.sp, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                if (split.extra == 0) {
                    Text(money(split.each), color = pine, fontWeight = FontWeight.Bold,
                        fontSize = if (split.each >= 100000000) 27.sp else 40.sp)
                } else {
                    lines.forEach { Text(it, color = pine, fontSize = 21.sp, fontWeight = FontWeight.Bold) }
                }
                Canvas(Modifier.fillMaxWidth().height(16.dp)) {
                    drawLine(pine.copy(alpha = .35f), Offset(0f,center.y), Offset(size.width,center.y),
                        1.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f,9f)))
                }
                ReceiptLine("Bill", split.bill)
                ReceiptLine("Tip ($rate%)", split.tip)
                ReceiptLine("Total", split.total, true)
            }
            Button(onClick = {
                share("Fair Share\nBill: ${money(split.bill)}\nTip ($rate%): ${money(split.tip)}\nTotal: ${money(split.total)}\n\n" + lines.joinToString("\n"))
            }, enabled = split.bill > 0, modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp), shape = curve) {
                Text("Share split", fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun Step(sign: String, label: String, enabled: Boolean, action: () -> Unit) {
    FilledTonalIconButton(onClick = action, enabled = enabled,
        modifier = Modifier.size(50.dp).semantics { contentDescription = label },
        colors = IconButtonDefaults.filledTonalIconButtonColors(containerColor = panel, contentColor = leaf)) {
        Text(sign, fontSize = 25.sp)
    }
}

@Composable
private fun ReceiptLine(label: String, amount: Long, bold: Boolean = false) {
    val weight = if (bold) FontWeight.Bold else FontWeight.Normal
    Row {
        Text(label, Modifier.weight(1f), color = pine, fontWeight = weight)
        Text(money(amount), color = pine, fontWeight = weight)
    }
}
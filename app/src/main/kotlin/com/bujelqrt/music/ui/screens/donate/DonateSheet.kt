// the "arigatou! :3" sheet with the actual places to donate, opened from donate us! or a dev's profile

package com.bujelqrt.music.ui.screens.donate

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.bujelqrt.music.R
import com.bujelqrt.music.ui.component.PopupSheetState
import com.bujelqrt.music.ui.component.RemoteFocus
import com.bujelqrt.music.ui.component.pressBounce
import com.bujelqrt.music.ui.player.menu.MenuRowSurface
import com.bujelqrt.music.ui.screens.update.VersionRing
import com.bujelqrt.music.ui.screens.update.openUrl
import com.bujelqrt.music.ui.component.sheetHandleRoom

const val QrisImageUrl = "https://cdn.zass.in/PBycUmbHSm.jpg"

// the title tucks up over her faded bottom by this much, like the mock
private val TitleOverlap = 18.dp

/** shows the donate sheet, on top of the support sheet when that's what opened it */
fun PopupSheetState.showDonateSheet() {
    val popup = this
    show(
        fullBleed = true,
        buttonBar = { DonatePillButton(text = stringResource(R.string.donate_dismiss_button), onClick = popup::dismiss, quiet = true) },
    ) {
        DonateSheetContent(popup = popup)
    }
}

private fun PopupSheetState.showQrisSheet() {
    val popup = this
    show(
        buttonBar = { DonatePillButton(text = stringResource(R.string.done), onClick = popup::dismiss) },
    ) {
        QrisSheetContent()
    }
}

@Composable
private fun DonateSheetContent(popup: PopupSheetState) {
    val scroll = rememberScrollState()
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val characterWidth = characterWidth(maxWidth, maxHeight)
        // the page starts under the sheet's handle now, so the ring and the first row sit that much lower
        val room = sheetHandleRoom()

        VersionRing(
            text = "BUZZLE MUSIC",
            modifier =
                Modifier
                    .align(Alignment.TopEnd)
                    // centred just in from the top-right corner so the sheet's edge cuts it off, and takes no room of its own
                    .layout { measurable, constraints ->
                        val loose =
                            constraints.copy(
                                minWidth = 0,
                                minHeight = 0,
                                maxWidth = Constraints.Infinity,
                                maxHeight = Constraints.Infinity,
                            )
                        val placeable = measurable.measure(loose)
                        layout(0, 0) { placeable.place(x = (-198).dp.roundToPx(), y = (room - 109.dp).roundToPx()) }
                    }.graphicsLayer { translationY = -scroll.value.toFloat() },
        )

        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .verticalScroll(scroll)
                    .padding(top = room)
                    .padding(horizontal = 26.dp),
        ) {
            Spacer(Modifier.height(CharacterTop))
            DonateCharacter(
                width = characterWidth,
                overlapBelow = TitleOverlap,
                modifier = Modifier.align(Alignment.CenterHorizontally),
            )
            Text(
                text = stringResource(R.string.donate_thank_you_title),
                fontSize = 36.sp,
                lineHeight = 40.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-1.2).sp,
                color = Color.White,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = stringResource(R.string.donate_subtitle),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.3).sp,
                color = DonateSoftText,
            )

            Spacer(Modifier.height(24.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                DonateLinkRow(
                    title = "QRIS",
                    subtitle = "Tap to show QRIS",
                    icon = Icons.Rounded.QrCode2,
                    iconSize = 22.dp,
                    iconTint = Color.Black,
                    onClick = { popup.showQrisSheet() },
                )
            }

            Spacer(Modifier.height(22.dp))
            Text(
                text = stringResource(R.string.donate_note),
                fontSize = 14.sp,
                lineHeight = 19.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.3).sp,
                color = DonateSoftText,
            )
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun QrisSheetContent() {
    val context = LocalContext.current
    val scroll = rememberScrollState()
    var loading by remember { mutableStateOf(true) }
    var failed by remember { mutableStateOf(false) }
    val request =
        remember(context) {
            ImageRequest
                .Builder(context)
                .data(QrisImageUrl)
                .crossfade(true)
                .build()
        }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier =
            Modifier
                .fillMaxWidth()
                .verticalScroll(scroll)
                .padding(top = sheetHandleRoom() + 8.dp),
    ) {
        Text(
            text = "QRIS",
            fontSize = 32.sp,
            lineHeight = 36.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = (-1.0).sp,
            color = Color.White,
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "Scan QRIS untuk dukung Buzzle Music",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = (-0.2).sp,
            color = DonateSoftText,
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.height(18.dp))
        Box(
            contentAlignment = Alignment.Center,
            modifier =
                Modifier
                    .fillMaxWidth()
                    .heightIn(min = 240.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .background(Color.White)
                    .clickable { context.openUrl(QrisImageUrl) }
                    .padding(12.dp),
        ) {
            AsyncImage(
                model = request,
                contentDescription = "QRIS",
                contentScale = ContentScale.Fit,
                onLoading = {
                    loading = true
                    failed = false
                },
                onSuccess = {
                    loading = false
                    failed = false
                },
                onError = {
                    loading = false
                    failed = true
                },
                modifier = Modifier.fillMaxWidth(),
            )
            if (loading) {
                CircularProgressIndicator(
                    color = Color.Black,
                    strokeWidth = 2.5.dp,
                    modifier = Modifier.size(32.dp),
                )
            }
            if (failed) {
                Text(
                    text = "Gagal memuat QRIS. Ketuk untuk buka di browser.",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black.copy(alpha = 0.72f),
                    modifier = Modifier.padding(16.dp),
                )
            }
        }
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun DonateLinkRow(
    title: String,
    icon: ImageVector,
    iconSize: Dp,
    onClick: () -> Unit,
    subtitle: String? = null,
    iconTint: Color = Color.Unspecified,
) {
    val interaction = remember { MutableInteractionSource() }
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier =
            Modifier
                .pressBounce(interaction, pressedScale = 0.97f)
                .fillMaxWidth()
                .heightIn(min = 54.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(MenuRowSurface)
                .clickable(interactionSource = interaction, indication = RemoteFocus, onClick = onClick)
                .padding(horizontal = 11.dp, vertical = 10.dp),
    ) {
        // plain white, not themed: the brand marks inside only read on a light badge
        Box(
            contentAlignment = Alignment.Center,
            modifier =
                Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color.White),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(iconSize),
            )
        }
        Spacer(Modifier.width(18.dp))
        Column(Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.3).sp,
                color = Color.White.copy(alpha = 0.88f),
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White.copy(alpha = 0.45f),
                )
            }
        }
    }
}

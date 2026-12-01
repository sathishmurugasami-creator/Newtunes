// Relay Music UI additions, licensed under the project's GPL-3.0 license.
package echo.music.iad1tya.ui.screens

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import echo.music.iad1tya.R

@Composable
internal fun RelayHomeActions(navController: NavController) {
  Column(
    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
    verticalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    Text(
      text = stringResource(R.string.relay_listen),
      style = MaterialTheme.typography.headlineLarge,
      fontWeight = FontWeight.Bold,
    )
    RelayAction(
      title = R.string.search,
      icon = R.drawable.search,
      modifier = Modifier.fillMaxWidth(),
      featured = true,
      onClick = { navController.navigate(Screens.Search.route) { launchSingleTop = true } },
    )
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      RelayAction(
        title = R.string.recognition,
        icon = R.drawable.relay_wave,
        modifier = Modifier.weight(1f),
        onClick = { navController.navigate("recognition") { launchSingleTop = true } },
      )
      RelayAction(
        title = Screens.Library.titleId,
        icon = Screens.Library.iconIdInactive,
        modifier = Modifier.weight(1f),
        onClick = { navController.navigate(Screens.Library.route) { launchSingleTop = true } },
      )
    }
  }
}

@Composable
private fun RelayAction(
  @StringRes title: Int,
  @DrawableRes icon: Int,
  modifier: Modifier,
  featured: Boolean = false,
  onClick: () -> Unit,
) {
  val palette = MaterialTheme.colorScheme
  Card(
    onClick = onClick,
    modifier = modifier,
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(
      containerColor = if (featured) palette.primaryContainer else palette.surfaceContainer,
      contentColor = if (featured) palette.onPrimaryContainer else palette.onSurface,
    ),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Icon(painterResource(icon), contentDescription = null, modifier = Modifier.size(22.dp))
      Text(
        text = stringResource(title),
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.SemiBold,
      )
    }
  }
}

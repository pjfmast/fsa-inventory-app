package avd.fsa.inventoryapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// done step 5. Create item Entity
@Entity(tableName = "items")
data class Item(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val price: Double,
    val quantity: Int
)
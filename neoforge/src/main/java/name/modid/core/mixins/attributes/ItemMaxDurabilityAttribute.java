package name.modid.core.mixins.attributes;

import org.spongepowered.asm.mixin.Mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;

import name.modid.core.api.modifiers.config.utils.ModifierUtils;
import name.modid.core.content.registries.AttributesRegistry;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.item.ItemStack;

@Mixin(ItemStack.class)
public abstract class ItemMaxDurabilityAttribute {
  @WrapMethod(method = "getMaxDamage")
  private int addDurabilityBonus(Operation<Integer> original) {
    ItemStack itemStack = (ItemStack) (Object) this;
    int baseMax = original.call();
    AttributeModifiersComponent attr = itemStack
        .getOrDefault(DataComponentTypes.ATTRIBUTE_MODIFIERS, AttributeModifiersComponent.DEFAULT);
    double bonusDurability = ModifierUtils.getAttributeDelta(
        attr,
        AttributesRegistry.MAX_DURABILITY_ATTRIBUTE,
        baseMax);

    return bonusDurability != 0 ? Math.max(1, baseMax + (int) Math.round(bonusDurability)) : baseMax;
  }
}

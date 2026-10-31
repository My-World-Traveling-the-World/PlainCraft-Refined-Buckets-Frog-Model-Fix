package local.plaincraft.refinedbucketsfrogfix;

import java.util.Optional;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.class_2561;
import net.minecraft.class_2960;

public final class PlainCraftRefinedBucketsFrogModelFix implements ModInitializer {
   public static final String MOD_ID = "plaincraft_refined_buckets_frog_model_fix";

   public void onInitialize() {
      Optional var1 = FabricLoader.getInstance().getModContainer("plaincraft_refined_buckets_frog_model_fix");
      if (var1.isEmpty()) {
         System.err.println("[PlainCraft Refined Buckets Frog Model Fix] WARN: Mod container missing; model fixes pack was not registered.");
      } else {
         boolean var2 = ResourceManagerHelper.registerBuiltinResourcePack(
            class_2960.method_60655("plaincraft_refined_buckets_frog_model_fix", "fixes"),
            (ModContainer)var1.get(),
            class_2561.method_43470("PlainCraft Refined Buckets Frog Model Fix"),
            ResourcePackActivationType.ALWAYS_ENABLED
         );
         if (var2) {
            System.out.println("[PlainCraft Refined Buckets Frog Model Fix] Registered always-enabled model fixes pack.");
         } else {
            System.err.println("[PlainCraft Refined Buckets Frog Model Fix] WARN: Failed to register model fixes pack.");
         }
      }
   }
}

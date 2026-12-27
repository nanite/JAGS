package com.unrealdinnerbone.jags.neo;

import com.unrealdinnerbone.jags.JAGS;
import com.unrealdinnerbone.jags.neo.data.LootModifierGenerator;
import com.unrealdinnerbone.jags.neo.data.NeoBlockTagGenerator;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@Mod(JAGS.MOD_ID)
public class JAGSNeo {
    
    public JAGSNeo(IEventBus eventBus) {
        JAGS.init();
        eventBus.addListener(JAGSNeo::onData);
    }

    private static void onData(GatherDataEvent.Client event) {
        event.addProvider(LootModifierGenerator::new);
        event.addProvider(NeoBlockTagGenerator::new);
    }
}

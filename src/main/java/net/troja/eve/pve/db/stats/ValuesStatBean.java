package net.troja.eve.pve.db.stats;

import lombok.Data;

@Data
public class ValuesStatBean {
    private long reward;
    private long bounty;
    private long loot;

    public ValuesStatBean(final Long reward, final Long bounty, final Long loot) {
        super();
        this.reward = reward == null ? 0 : reward;
        this.bounty = bounty == null ? 0 : bounty;
        this.loot = loot == null ? 0 : loot;
    }
}

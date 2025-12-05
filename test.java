public void manualSign(SendSampleManualSignCmd manualSignCmd) {
        if (ValidateUtils.isNotEmptyCollection(delivery.getDeliveryTrackList())) {
            //在轨迹中追加一条签收记录
            delivery.getDeliveryTrackList().add(DeliveryTrack.init(itemVO));
        } else {
            //历史无数据，增加一个签收记录
            delivery.setDeliveryTrackList(Lists.newArrayList(DeliveryTrack.init(itemVO)));
        }

        delivery.getDeliveryTrackList().sort(Comparator.comparing(DeliveryTrack::getUpdateTime).reversed());
        delivery.refreshExceptionStatus(deliveryExceptionDelayTime);
        sendSampleDeliveryRepository.update(delivery);

        //物流变化后触发修改寄样单状态
        this.deliveryChangeUpdateSendSample(delivery, delivery.getDeliveryNumber());
    }